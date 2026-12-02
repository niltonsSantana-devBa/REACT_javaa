import { Component, inject, signal } from '@angular/core';
import { Cliente } from '../../models/cliente';
import { ClienteService } from '../../services/cliente';

@Component({
  selector: 'app-cadastrar',
  imports: [],
  templateUrl: './cadastrar.html',
  styleUrl: './cadastrar.css',
})
export class Cadastrar {
   private clienteService = inject(ClienteService);

   // campos do formulário ligados aos inputs do template
   nome = signal('');
   email = signal('');
   telefone = signal('');

   // mensagem de retorno do cadastro
   mensagem = signal('');
   erro = signal(false);

   // função para cadastrar o cliente
   cadastrar() {
      const cliente: Cliente = {
        nome: this.nome(),
        email: this.email(),
        telefone: this.telefone(),
      };

      this.clienteService.cadastrar(cliente).subscribe({
      next: () => {
        this.nome.set('');
        this.email.set('');
        this.telefone.set('');
        this.mensagem.set('Cliente cadastrado com sucesso!');
        this.erro.set(false);
      },
      error: (error) => {
        console.error('Erro ao cadastrar cliente:', error);
        this.mensagem.set('Não foi possível cadastrar o cliente.');
        this.erro.set(true);
      }
      });
   }
}
