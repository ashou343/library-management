import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Books } from './books';

// Groupe de tests pour le composant Books
describe('Books', () => {

  let component: Books; // instance du composant Books à tester
  let fixture: ComponentFixture<Books>; // environnement de test Angular pour manipuler le composant

  // Cette fonction s'exécute avant chaque test
  beforeEach(async () => {
    // Configuration du module de test Angular
    await TestBed.configureTestingModule({
      imports: [Books], // import du composant Books (Standalone Component)
    }).compileComponents(); // compilation des composants

    // Création de l'instance du composant dans l'environnement de test
    fixture = TestBed.createComponent(Books);
    component = fixture.componentInstance; // récupération de l'instance réelle du composant
    await fixture.whenStable(); // attendre que toutes les opérations asynchrones soient terminées
  });

  // Test simple qui vérifie que le composant est bien créé
  it('should create', () => {
    expect(component).toBeTruthy(); // le composant existe et est instancié
  });
});
