import { Component, inject, signal } from '@angular/core';
import { ClienteService } from '../../services/cliente';
import { Cliente } from '../../models/cliente';

@Component({
  selector: 'app-clientes',
  imports: [],
  templateUrl: './clientes.html',
  styleUrl: './clientes.css',
})
export class Clientes {
  private clienteService = inject(ClienteService);
  clientes = signal<Cliente[]>([]);

  ngOnInit(): void { this.clienteService.listar().subscribe({
    next: (dados) => this.clientes.set(dados),
    error: (error) => console.error('Erro ao listar clientes:', error)
  });
  }
}
