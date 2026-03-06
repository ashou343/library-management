import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root', // rend le service disponible dans toute l'application
})
export class AdminService {

  private baseUrl = 'http://localhost:8080/api/admin'; // URL de base de l'API backend

  constructor(private http: HttpClient) { } // injection du service HTTP pour appeler l'API

  // récupérer le nombre total d'utilisateurs
  getUsersCount(): Observable<number>{
    return this.http.get<number>(`${this.baseUrl}/users/count`)
  }

  // récupérer le nombre total de livres
  getBooksCount(): Observable<number> {
    return this.http.get<number>(`${this.baseUrl}/books/count`);
  }

  // récupérer le nombre total de catégories
  getCategoriesCount(): Observable<number> {
    return this.http.get<number>(`${this.baseUrl}/categories/count`);
  }

  // récupérer le nombre total d'emprunts
  getBorrowsCount(): Observable<number> {
    return this.http.get<number>(`${this.baseUrl}/emprunts/count`);
  }

  // récupérer la liste des utilisateurs
  getUsers(){
    return this.http.get<any[]>(`${this.baseUrl}/users`)
  }

  // récupérer la liste des livres
  getAllBooks(){
    return this.http.get<any[]>(`${this.baseUrl}/books`)
  }

  // récupérer la liste des catégories
  getAllCategories(){
    return this.http.get<any[]>(`${this.baseUrl}/categories`)
  }

  // récupérer la liste des emprunts
  getAllBorrows(){
    return this.http.get<any[]>(`${this.baseUrl}/emprunts`)
  }
}