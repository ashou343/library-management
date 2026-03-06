import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component } from '@angular/core';
import { AdminService } from '../../core/service/admin-service';
import { AuthService } from '../../core/service/auth';
import { User } from '../../core/user.model';

@Component({
  selector: 'app-books',          // balise HTML pour utiliser ce composant
  imports: [CommonModule],        // module Angular importé
  templateUrl: './books.html',    // fichier HTML du composant
  styleUrl: './books.css',        // fichier CSS du composant
})
export class Books {

  user: User | null = null       // utilisateur connecté
  books: any[] = []              // liste des livres

  // navigation vers différentes pages admin
  goToHomeAdmin = "admin";
  goToCategoryPage = "admin/categories";
  goToUsersPage = "admin/users";
  goToBooksPage = "admin/books";
  goToBorrowsPage = "admin/borrows";

  constructor(
    private adminService: AdminService, // service pour récupérer les données admin
    private authService: AuthService,   // service pour l'authentification
    private cd: ChangeDetectorRef       // pour forcer la détection de changements
  ) { }

  // déconnexion de l'utilisateur
  logout(){
    this.authService.logout();
  }

  // récupérer tous les livres depuis le backend
  getBooks(){
    this.adminService.getAllBooks().subscribe(data=>{
      this.books = data;
      this.cd.detectChanges(); // mettre à jour la vue
    });
  }

  // initialisation du composant
  ngOnInit(){
    this.user = this.authService.getUser(); // récupérer l'utilisateur connecté
    this.getBooks();                        // charger la liste des livres
  }
}