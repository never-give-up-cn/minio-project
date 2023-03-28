package com.wusuowei.library.service;

import com.wusuowei.library.model.po.Book;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author lgy
 * @since 2023-03-28
 */
public interface BookService extends IService<Book> {

    List<Book> listContainCategory();
}
