import { Component, inject, OnInit } from '@angular/core';
import { CalendarOptions } from '@fullcalendar/core';

import { FullCalendarModule } from '@fullcalendar/angular';

import dayGridPlugin from '@fullcalendar/daygrid';
import interactionPlugin from '@fullcalendar/interaction';
import timeGridPlugin from '@fullcalendar/timegrid';
import esLocale from '@fullcalendar/core/locales/es';

import { CitasService } from '../../services/citas.service';

@Component({
  selector: 'app-calendario',
  standalone: true,
  imports: [FullCalendarModule],
  templateUrl: './calendario.component.html',
  styleUrl: './calendario.component.css'
})
export class CalendarioComponent implements OnInit {

  calendarOptions!: CalendarOptions;
  private citaService = inject(CitasService);


  ngOnInit(): void {
    this.cargarEventos();
  }

  cargarEventos() {
    this.citaService.listar().subscribe((citas) => {

      const eventos = citas || []; // 🔥 clave

      citas = [
        {
          title: 'Cita cliente',
          start: '2026-03-06T10:00:00'
        },
        {
          title: 'Mantención equipo',
          start: '2026-03-08T15:30:00'
        }
      ];

      this.calendarOptions = {
        plugins: [dayGridPlugin, timeGridPlugin, interactionPlugin],
        initialView: 'timeGridWeek', // 🔥 vista con horas
        editable: true,
        locale: esLocale,
        

         events: citas.map(cita => ({
            id: cita.id?.toString(), // 🔥 clave
            title: cita.title,
            start: cita.start,
            end: cita.end
          })),

        // 🟢 crear cita
        dateClick: (info) => {
          const title = prompt("Nueva cita");

          if (title) {
            const nueva = {
              title,
              start: info.dateStr
            };

            this.citaService.crear(nueva).subscribe(() => {
              this.cargarEventos();
            });
          }
        },

        // 🟡 mover cita (drag & drop)
        eventDrop: (info) => {

          if (!info.event.start) return;

          const evento = {
            title: info.event.title,
            start: info.event.start.toISOString() // 🔥 aquí
          };

          this.citaService.actualizar(Number(info.event.id), evento)
            .subscribe();
        },

        // 🔵 editar o eliminar
        eventClick: (info) => {

          const opcion = prompt("1: Editar, 2: Eliminar");

          if (opcion === "1") {
            const nuevoTitulo = prompt("Nuevo título", info.event.title);

            if (nuevoTitulo && info.event.start) {
              this.citaService.actualizar(Number(info.event.id), {
                title: nuevoTitulo,
                start: info.event.start.toISOString() // ✅ ya es seguro
              }).subscribe(() => this.cargarEventos());
            }
          }

          if (opcion === "2") {
            this.citaService.eliminar(Number(info.event.id))
              .subscribe(() => this.cargarEventos());
          }
        }
      };

    });
  }

}
