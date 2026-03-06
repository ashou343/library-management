import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Categories } from './categories';

// Tests du composant Categories
describe('Categories', () => {

  let component: Categories; // instance du composant
  let fixture: ComponentFixture<Categories>; // environnement de test Angular

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Categories], // import du composant à tester
    }).compileComponents();

    fixture = TestBed.createComponent(Categories); // création du composant
    component = fixture.componentInstance; // récupération de l'instance
    await fixture.whenStable(); // attendre la fin des opérations asynchrones
  });

  // Vérifie que le composant est bien créé
  it('should create', () => {
    expect(component).toBeTruthy();
  });
});