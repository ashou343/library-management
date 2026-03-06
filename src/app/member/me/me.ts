import { Component, OnInit } from '@angular/core';
import { User } from '../../core/user.model';
import { AuthService } from '../../core/service/auth';

@// Définition du composant Angular
@Component({
  selector: 'app-me', // balise HTML pour utiliser ce composant
  imports: [],
  templateUrl: './me.html', // fichier HTML du composant
  styleUrl: './me.css', // fichier CSS du composant
})

export class MeComponent implements OnInit {

  user: User | null = null // variable qui stocke l'utilisateur connecté

  constructor(private authService: AuthService){} // injection du service d'authentification

  ngOnInit(): void {
    // récupération des informations de l'utilisateur connecté
    this.user = this.authService.getUser()
  }
}