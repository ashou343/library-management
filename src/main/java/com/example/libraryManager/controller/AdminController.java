package com.example.libraryManager.controller;

import com.example.libraryManager.dto.BookDto;
import com.example.libraryManager.dto.BorrowDto;
import com.example.libraryManager.dto.CategoryDto;
import com.example.libraryManager.dto.UserDto;
import com.example.libraryManager.model.Book;
import com.example.libraryManager.model.Borrow;
import com.example.libraryManager.model.Category;
import com.example.libraryManager.model.User;
import com.example.libraryManager.service.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * Controlleur pour la gestion de l'adminstration
 */
@RestController
@Tag(name = "Administration", description = "API de gestion de la bibliothèque pour les administrateurs")
@RequestMapping("/api/admin")
public class AdminController {

    private final UserService userService;
    private final CategoryService categoryService;
    private final BookService bookService;
    private final BorrowService borrowService;
    private final ReturnService returnService;

    /**
     *
     *
     * @param userService Injection pour le service des utilisateurs
     * @param categoryService Injection pour le service des categories
     * @param bookService Injection pour le service des livres
     * @param borrowService Injection pour le service des emprunts
     * @param returnService Injection pour le service des retours
     *
     */
    public AdminController(UserService userService, CategoryService categoryService, BookService bookService, BorrowService borrowService, ReturnService returnService) {
        this.userService = userService;
        this.categoryService = categoryService;
        this.bookService = bookService;
        this.borrowService = borrowService;
        this.returnService = returnService;
    }

    // Affichage des informations de l'adminstrateur

    /**
     * Retourne les informations de l'utilisateur connectee
     * @param authentication gestionnaire d'authentification
     * @return ResponseEntity
     */
    @Operation(summary = "Récupérer l'utilisateur connecté",
            description = "Retourne les informations de l'utilisateur actuellement authentifié")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Utilisateur trouvé"),
            @ApiResponse(responseCode = "401", description = "Utilisateur non authentifié")
    })
    @GetMapping("/me")
    public ResponseEntity<UserDto> getCurrentUser(Authentication authentication){
        User user = (User) authentication.getPrincipal();
        assert user != null;
        return ResponseEntity.status(HttpStatus.OK).body(user.toDto());
    }

    // Gestion des utilisateurs

    /**
     * Affichage de l'ensemble des utilisateurs(admin+membre)
     * @return ResponseEntity
     */
    @Operation(summary = "Lister tous les utilisateurs",
            description = "Retourne la liste de tous les utilisateurs (admins et membres)")
    @ApiResponse(responseCode = "200", description = "Liste récupérée avec succès")
    @GetMapping("/users")
    public ResponseEntity<List<UserDto>> getAllUser(){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUser().stream().map(User::toDto).collect(Collectors.toList()));
    }

    /**
     * Supprimer un utilisateur par son ID
     * @param id Long
     * @return ResponseEntity
     */
    @Operation(summary = "Supprimer un utilisateur",
            description = "Supprime un utilisateur en fonction de son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Utilisateur supprimé"),
            @ApiResponse(responseCode = "404", description = "Utilisateur non trouvé")
    })
    @DeleteMapping("/users/{id}")
    public ResponseEntity<List<String>> deleteUser(@PathVariable Long id){
        if(userService.deleteUser(id)){
            return ResponseEntity.status(HttpStatus.OK).body(List.of("success","Utlisateur supprimee !"));
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * afficher les infos d'un utilisateur par son ID
     * @param id Long
     * @return ResponseEntity
     */
    @Operation(summary = "Lister l'utilisateurs= dont l'id est pris en paramètre")
    @GetMapping("/users/{id}")
    public ResponseEntity<UserDto> getUserInformation(@PathVariable Long id){
        if (userService.findUserById(id) != null){
            return ResponseEntity.status(HttpStatus.OK).body(userService.findUserById(id).toDto());
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * affcihe le nombre d'utilisateurs
     * @return ResponseEntity
     */

    @GetMapping("/users/count")
    public ResponseEntity<Long> getUsersCount(){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getUsersCount());
    }

    // Gestion des categories

    /**
     * afficher l'ensemble des categories
     * @return ResponseEntity
     */
    @GetMapping("/categories")
    public ResponseEntity<List<CategoryDto>> getAllCategories(){
        return ResponseEntity.status(HttpStatus.OK).body(categoryService.getAllCategories().stream().map(
                Category::toDto
        ).collect(Collectors.toList()));
    }

    /**
     * enregistrer une categorie
     * @param categoryDto CategoryDto
     * @return ResponseEntity
     */
    @Operation(summary = "enregistrer une categorie")
    @PostMapping("/categories")
    public ResponseEntity<CategoryDto> saveCategory(@RequestBody CategoryDto categoryDto){
        Category category = new Category();
        category.setName(categoryDto.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.saveCategory(category).toDto());
    }

    /**
     * mettre a jour une categorie
     * @param id Long
     * @param categoryDto CategoryDto
     * @return ResponseEntity
     */
    @Operation(summary = "mettre a jour une categorie")
    @PutMapping("/categories/{id}")
    public ResponseEntity<CategoryDto> updateCategory(@PathVariable Long id, @RequestBody CategoryDto categoryDto){
        Category newCategory = new Category();
        newCategory.setName(categoryDto.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.updateCategory(id, newCategory).toDto());
    }

    /**
     * Supprimer une categorie par son ID
     * @param id Long
     * @return ResponseEntity
     */
    @DeleteMapping("/categories/{id}")
    public ResponseEntity<List<String>> deleteCategory(@PathVariable Long id){
        if (categoryService.deleteCategory(id)){
            return ResponseEntity.status(HttpStatus.OK).body(List.of("success","Categorie supprimee !"));
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * afficher le nombre de categorie
     * @return ResponseEntity
     */
    @GetMapping("/categories/count")
    public ResponseEntity<Long> getCategoriesCount(){
        return ResponseEntity.status(HttpStatus.OK).body(categoryService.getCategoriesCount());
    }

    // Gestion des Livres

    /**
     * recuperer tous les livres
     * @return ResponseEntity
     */
    @Operation(summary = "Lister tous les livres",
            description = "Retourne tous les livres enregistrés dans la bibliothèque")
    @ApiResponse(responseCode = "200", description = "Liste des livres récupérée")
    @GetMapping("/books")
    public ResponseEntity<List<BookDto>> getAllBooks(){
        return ResponseEntity.status(HttpStatus.OK).body(bookService.getAllBooks().stream().map(Book::toDto).collect(Collectors.toList()));
    }

    /**
     * enregister un livre
     * @param bookDto BookDto
     * @return ResponseEntity
     */
    @Operation(summary = "enregistrer un livre")
    @PostMapping("/books")
    public ResponseEntity<BookDto> saveBook(@RequestBody BookDto bookDto){
        Category category = categoryService.getCategoryById(bookDto.getCategoryId()).orElse(null);
        if (category != null){
            Book book = new Book();
            book.setTitle(bookDto.getTitle());
            book.setAuteur(bookDto.getAuteur());
            book.setIsbn(bookDto.getIsbn());
            book.setStatus(bookDto.getStatus());

            book.setCategory(category);
            return ResponseEntity.status(HttpStatus.CREATED).body(bookService.saveBook(book).toDto());
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * recuperer les informations d'un livre
     * @param id Long
     * @return ResponseEntity
     */
    @Operation(summary = "recuperer les information d'un livre")
    @GetMapping("/books/{id}")
    public ResponseEntity<BookDto> getBookInformation(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(bookService.getBookInformation(id).toDto());
    }

    /**
     * mettre a jour un livre
     * @param id Long
     * @param bookDto BookDto
     * @return ResponseEntity
     */
    @Operation(summary = "mettre a jour un livre")
    @PutMapping("/books/{id}")
    public ResponseEntity<BookDto> updateBook(@PathVariable Long id, @RequestBody BookDto bookDto){
        Category category = categoryService.getCategoryById(bookDto.getCategoryId()).orElse(null);
        if (category != null){
            Book book = new Book();
            book.setTitle(bookDto.getTitle());
            book.setAuteur(bookDto.getAuteur());
            book.setIsbn(bookDto.getIsbn());
            book.setStatus(bookDto.getStatus());

            book.setCategory(category);
            return ResponseEntity.status(HttpStatus.CREATED).body(bookService.updateBook(id, book).toDto());
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * recuperer le nombre de livre en base
     * @return ResponseEntity
     */
    @Operation(summary = "recuperer le nombre de livre en base")
    @GetMapping("/books/count")
    public ResponseEntity<Long> getBooksCount(){
        return ResponseEntity.status(HttpStatus.OK).body(bookService.getBooksCount());
    }

    /**
     * supprimer un livre par son ID
     * @param id Long
     * @return ResponseEntity
     */
    @Operation(summary = "supprimer un livre par son id")
    @DeleteMapping("/books/{id}")
    public ResponseEntity<List<String>> deleteBook(@PathVariable Long id){
        if(bookService.deleteBooK(id)){
            return ResponseEntity.status(HttpStatus.OK).body(List.of("success","Livre supprimee !"));
        }
        return ResponseEntity.notFound().build();
    }

    // Gestion des emprunts

    /**
     * recuperer le total d'emprunt
     * @return ResponseEntity
     */
    @Operation(summary = "retourner le total d'emprunt")
    @GetMapping("/emprunts/count")
    public ResponseEntity<Long> getBorrowCount(){
        return ResponseEntity.status(HttpStatus.OK).body(borrowService.getBorrowCount());
    }

    /**
     * retourne la liste des emprunts
     * @return ResponseEntity
     */
    @Operation(summary = "retourne la liste des emprunts")
    @GetMapping("/emprunts/")
    public ResponseEntity<List<BorrowDto>> getAllBorrows(){
        return ResponseEntity.status(HttpStatus.OK).body(borrowService.getAllBorrows().stream().map(Borrow::toDto).collect(Collectors.toList()));
    }

    // Gestion des retours

    /**
     * retourne le total de retours
     * @return ResponseEntity
     */
    @Operation(summary = "retourne le total de retours")
    @GetMapping("/returns/count")
    public ResponseEntity<Long> getReturnsCount(){
        return ResponseEntity.status(HttpStatus.OK).body(returnService.getReturnsCount());
    }

    /**
     * affiche tous les retours
     * @return ResponseEntity
     */
    @Operation(summary = "affiche tous les retours")
    @GetMapping("/returns/")
    public ResponseEntity<List<BorrowDto>> getAllReturns(){
        return ResponseEntity.status(HttpStatus.OK).body(returnService.getAllReturns().stream().map(Borrow::toDto).collect(Collectors.toList()));
    }

}
