import { AuthService } from './../../core/service/auth';
import { AdminService } from './../../core/service/admin-service';
import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { User } from '../../core/user.model';

@Component({
  selector: 'app-categories', // balise HTML pour utiliser ce composant
  imports: [CommonModule],    // module Angular importé
  templateUrl: './categories.html',
  styleUrl: './categories.css',
})
export class Categories implements OnInit {

  constructor(private adminService: AdminService, private authService: AuthService, private cd: ChangeDetectorRef) { }
  user: User | null = null // utilisateur connecté

  categories: any[] = [] // liste des emprunts

  logout(){
    this.authService.logout();
  }
// navigation vers différentes pages admin
  goToHomeAdmin = "admin";
  goToCategoryPage = "admin/categories"
  goToUsersPage = "admin/users"
  goToBooksPage =  "admin/books";
    goToBorrowsPage = "admin/borrows"

  getCategories(){
    this.adminService.getAllCategories().subscribe(data=>{
      this.categories = data
      this.cd.detectChanges()
    })
  }
// initialisation du composant
  ngOnInit(){
    this.user = this.authService.getUser() // récupérer l'utilisateur connecté
    this.getCategories(); // charger la liste des catégories
  }
  }
