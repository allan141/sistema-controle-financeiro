import { Routes } from '@angular/router';
import { MainLayoutComponent } from './layout/components/main-layout/main-layout';
import { DashboardComponent } from './features/dashboard/pages/dashboard/dashboard';
import { LancamentosListComponent } from './features/lancamentos/pages/lancamentos-list/lancamentos-list';
import { LancamentoFormComponent } from './features/lancamentos/pages/lancamento-form/lancamento-form';

export const routes: Routes = [
  {
    path: '',
    component: MainLayoutComponent,
    children: [
      {
        path: '',
        component: DashboardComponent
      },
      {
        path: 'lancamentos',
        component: LancamentosListComponent
      },
      {
        path: 'lancamentos/novo',
        component: LancamentoFormComponent
      },
      {
        path: 'lancamentos/editar/:id',
        component: LancamentoFormComponent
      }
    ]
  }
];