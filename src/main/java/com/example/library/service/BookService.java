package com.example.library.service;

import com.example.library.model.entity.Book;
import com.example.library.model.request.BookRequest;
import com.example.library.model.response.APIResponse;
import com.example.library.model.response.PageData;

public interface BookService {

    APIResponse<PageData<Book>> findAllBook(int page, int size);

    APIResponse<Book> findBookById(Long id);

    APIResponse<Book> addBook(BookRequest request);

    APIResponse<Book> updateBook(Long id, BookRequest request);

    APIResponse<String> deleteBookById(Long id);
}
