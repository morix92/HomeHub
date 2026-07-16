import { Routes } from '@angular/router';
import { TestFirstMilestone } from './test-first-milestone/test-first-milestone';

export const routes: Routes = [
    {
        path: '',
        redirectTo: 'test',
        pathMatch: 'full'
    },
    {
        path:'test',
        loadComponent: () => import('./test-first-milestone/test-first-milestone').then(m => m.TestFirstMilestone)
    }
];
