import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Cita } from '../model/cita';
import { of } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class CitasService {

  private API = "http://localhost:8080/api/v1/svua/auth";
  private http = inject(HttpClient);

  listar() {
    return of([] as Cita[]);
    //return this.http.get<Cita[]>(this.API);
  }

  crear(cita: Cita) {
    return this.http.post<Cita>(this.API, cita);
  }

  actualizar(id: number, cita: Cita) {
    return this.http.put(`${this.API}/${id}`, cita);
  }

  eliminar(id: number) {
    return this.http.delete(`${this.API}/${id}`);
  }

}
