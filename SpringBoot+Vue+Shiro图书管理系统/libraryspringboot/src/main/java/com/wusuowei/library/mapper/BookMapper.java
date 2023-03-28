package com.wusuowei.library.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wusuowei.library.model.po.Book;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author lgy
 */
public interface BookMapper extends BaseMapper<Book> {

    List<Book> getListBook();
}
