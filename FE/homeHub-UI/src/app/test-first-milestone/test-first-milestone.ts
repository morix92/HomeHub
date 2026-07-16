import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { ChangeDetectorRef, Component } from '@angular/core';

@Component({
  selector: 'app-test-first-milestone',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './test-first-milestone.html',
  styleUrl: './test-first-milestone.css'
})
export class TestFirstMilestone {

  message = '';
  loading = false;

  constructor(private http: HttpClient, private cdr: ChangeDetectorRef) {}

  test(): void {
    console.log('TEST AVVIATO');

    this.loading = true;
    this.message = '';

    this.http.get<{ message: string }>('/api/test')
      .subscribe({
        next: (response) => {

          this.message = response.message;
          this.cdr.detectChanges();
          console.log(response.message);

          setTimeout(() => {
            this.message = '';
            this.loading = false;
            console.log('Pulsante riabilitato');
            this.cdr.detectChanges();

          }, 3000);
        },
        error: () => {

          this.message = 'Errore backend. Test FALLITO';
          this.loading = false;

          this.cdr.detectChanges();
        }
      });
  }

}