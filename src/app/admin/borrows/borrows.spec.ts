import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Borrows } from './borrows';

// Tests du composant Borrows
describe('Borrows', () => {

  let component: Borrows; // instance du composant
  let fixture: ComponentFixture<Borrows>; // environnement de test Angular

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Borrows], // import du composant à tester
    }).compileComponents();

    fixture = TestBed.createComponent(Borrows); // création du composant
    component = fixture.componentInstance; // récupération de l'instance
    await fixture.whenStable(); // attendre la fin des opérations asynchrones
  });

  // Vérifie que le composant est bien créé
  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
