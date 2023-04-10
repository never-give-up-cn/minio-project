package com.wusuowei.library.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.wusuowei.library.model.po.Book;
import com.wusuowei.library.service.BookService;
import com.wusuowei.library.utils.R;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author lgy
 */
@Slf4j
@RestController
@Api(value = "图书管理接口",tags = "图书管理接口")
public class BookController {

    @Autowired
    BookService bookService;

    @GetMapping("/books")
    public R list() throws Exception {
        LambdaQueryWrapper<Book> wrapper = new LambdaQueryWrapper<>();
        List<Book> list = bookService.listContainCategory();
        return R.ok().setData(list);
    }

    @PostMapping("/books")
    public R addOrUpdate(@RequestBody Book book) throws Exception {
        bookService.saveOrUpdate(book);
        return R.ok().setData(book);
    }

    @PostMapping("/delete")
    public R delete(@RequestBody Book book) throws Exception {
        bookService.removeById(book.getId());
        return R.ok();
    }


    @GetMapping("/categories/{cid}/books")
    public R listByCategory(@PathVariable("cid") int cid) throws Exception {
        if (0 != cid) {
            LambdaQueryWrapper<Book> wrapper = new LambdaQueryWrapper<>();
            return R.ok().setData(bookService.list(wrapper.eq(Book::getCid,cid)));
        } else {
            return list();
        }
    }

    @GetMapping("/search")
    public R findPage(@RequestParam String keywords){
        LambdaQueryWrapper<Book> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(Book::getTitle,keywords).or().like(Book::getAuthor,keywords);
        List<Book> list = bookService.list(wrapper);
        return R.ok().setData(list);
    }
}
