import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Me } from './me';

// Tests du composant Me
describe('Me', () => {

  let component: Me; // instance du composant
  let fixture: ComponentFixture<Me>; // environnement de test Angular

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Me], // import du composant à tester
    }).compileComponents();

    fixture = TestBed.createComponent(Me); // création du composant
    component = fixture.componentInstance; // récupération de l'instance
    await fixture.whenStable(); // attendre les opérations asynchrones
  });

  // Vérifie que le composant est bien créé
  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
