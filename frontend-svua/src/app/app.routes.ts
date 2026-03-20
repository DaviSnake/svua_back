import { Routes } from '@angular/router';
import { LoginComponent } from './auth/login/login.component';
import { authGuard } from './guards/auth.guard';
import { CalendarioComponent } from './calendar/calendario/calendario.component';
import { LayoutComponent } from './layout/layout.component';

export const routes: Routes = [
    {
        path:'', redirectTo:'/login', pathMatch: 'full'
    },
    { path: 'login', component: LoginComponent },
    {
        path: 'inicio',
        component: LayoutComponent,
        canActivate: [authGuard], // 🔥 aquí
        children: [
            {
                path: 'calendario',
                component: CalendarioComponent
            }
        ]
    },
    { path: '**', redirectTo: 'calendario' }
];
