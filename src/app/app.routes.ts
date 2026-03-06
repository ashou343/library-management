import { Routes } from '@angular/router';

// Import des composants d'authentification
import { RegisterComponent } from './auth/register/register';
import { LoginComponent } from './auth/login/login';

// Import du dashboard administrateur
import { DashboardComponent } from './admin/dashboard/dashboard';

// Import des guards (sécurité des routes)
import { adminGuard } from './core/guards/admin-guard';
import { memberGuard } from './core/guards/member-guard';

// Import des composants admin
import { Books } from './admin/books/books';
import { Users } from './admin/users/users';
import { Borrows } from './admin/borrows/borrows';
import { Categories } from './admin/categories/categories';

// Import des composants membre
import { MeComponent } from './member/me/me';
import { Borrow } from './member/borrow/borrow';
import { Catalogs } from './member/catalogs/catalogs';

export const routes: Routes = [

  // Route pour l'inscription
  {
    path: "register",
    component: RegisterComponent
  },

  // Route pour la connexion
  {
    path: "login",
    component: LoginComponent,
    pathMatch: 'full' // correspond exactement à /login
  },

  // Routes réservées aux administrateurs
  {
    path: 'admin',

    // Guard qui vérifie si l'utilisateur est admin
    canActivate: [adminGuard],

    // Routes enfants de /admin
    children: [

      // /admin → dashboard admin
      {
        path: '',
        component: DashboardComponent
      },

      // /admin/books → gestion des livres
      {
        path: 'books',
        component: Books
      },

      // /admin/users → gestion des utilisateurs
      {
        path: 'users',
        component: Users
      },

      // /admin/borrows → gestion des emprunts
      {
        path: 'borrows',
        component: Borrows
      },

      // /admin/categories → gestion des catégories
      {
        path: 'categories',
        component: Categories
      }
    ]
  },

  // Routes réservées aux membres
  {
    path: 'member',

    // composant principal membre
    component: MeComponent,

    // guard qui vérifie si l'utilisateur est un membre
    canActivate: [memberGuard],

    children: [

      // /member/me → profil du membre
      {
        path: 'me',
        component: MeComponent
      },

      // /member/catalogs → catalogue des livres
      {
        path: 'catalogs',
        component: Catalogs
      },

      // /member/borrows → livres empruntés
      {
        path: 'borrows',
        component: Borrow
      }
    ]
  },

  // Route par défaut si aucune route ne correspond
  // (souvent utilisée pour rediriger vers login)
  // {
  //   path: '**',
  //   component: LoginComponent
  // },
];