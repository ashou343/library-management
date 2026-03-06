import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Catalogs } from './catalogs';

// Tests du composant Catalogs
describe('Catalogs', () => {

  let component: Catalogs; // instance du composant
  let fixture: ComponentFixture<Catalogs>; // environnement de test Angular

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Catalogs], // import du composant à tester
    }).compileComponents();

    fixture = TestBed.createComponent(Catalogs); // création du composant
    component = fixture.componentInstance; // récupération de l'instance
    await fixture.whenStable(); // attendre les opérations async
  });

  // Test qui vérifie que le composant est bien créé
  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
