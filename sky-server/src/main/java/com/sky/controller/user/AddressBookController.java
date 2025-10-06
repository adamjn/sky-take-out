package com.sky.controller.user;

import com.sky.context.BaseContext;
import com.sky.entity.AddressBook;
import com.sky.result.ResponseEntityWrapper;
import com.sky.service.AddressBookService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/user/addressBook")
@Api(tags = "C端地址簿接口")
public class AddressBookController {

    @Autowired
    private AddressBookService addressBookService;

    /**
     * 查询当前登录用户的所有地址信息
     *
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("查询当前登录用户的所有地址信息")
    public ResponseEntity<ResponseEntityWrapper<List<AddressBook>>> list() {
        AddressBook addressBook = new AddressBook();
        addressBook.setUserId(BaseContext.getCurrentId());
        List<AddressBook> list = addressBookService.list(addressBook);
        return ResponseEntityWrapper.success(list);
    }

    /**
     * 新增地址
     *
     * @param addressBook
     * @return
     */
    @PostMapping
    @ApiOperation("新增地址")
    public ResponseEntity<ResponseEntityWrapper<Object>> save(@RequestBody AddressBook addressBook) {
        addressBookService.save(addressBook);
        return ResponseEntityWrapper.success();
    }

    @GetMapping("/{id}")
    @ApiOperation("根据id查询地址")
    public ResponseEntity<ResponseEntityWrapper<AddressBook>> getById(@PathVariable Long id) {
        AddressBook addressBook = addressBookService.getById(id);
        return ResponseEntityWrapper.success(addressBook);
    }

    /**
     * 根据id修改地址
     *
     * @param addressBook
     * @return
     */
    @PutMapping
    @ApiOperation("根据id修改地址")
    public ResponseEntity<ResponseEntityWrapper<Object>> update(@RequestBody AddressBook addressBook) {
        addressBookService.update(addressBook);
        return ResponseEntityWrapper.success();
    }

    /**
     * 设置默认地址
     *
     * @param addressBook
     * @return
     */
    @PutMapping("/default")
    @ApiOperation("设置默认地址")
    public ResponseEntity<ResponseEntityWrapper<Object>> setDefault(@RequestBody AddressBook addressBook) {
        addressBookService.setDefault(addressBook);
        return ResponseEntityWrapper.success();
    }

    /**
     * 根据id删除地址
     *
     * @param id
     * @return
     */
    @DeleteMapping
    @ApiOperation("根据id删除地址")
    public ResponseEntity<ResponseEntityWrapper<Object>> deleteById(Long id) {
        addressBookService.deleteById(id);
        return ResponseEntityWrapper.success();
    }

    /**
     * 查询默认地址
     */
    @GetMapping("default")
    @ApiOperation("查询默认地址")
    public ResponseEntity<ResponseEntityWrapper<AddressBook>> getDefault() {
        //SQL:select * from address_book where user_id = ? and is_default = 1
        AddressBook addressBook = new AddressBook();
        addressBook.setIsDefault(1);
        addressBook.setUserId(BaseContext.getCurrentId());
        List<AddressBook> list = addressBookService.list(addressBook);

        if (list != null && list.size() == 1) {
            return ResponseEntityWrapper.success(list.get(0));
        }

        return ResponseEntityWrapper.error("没有查询到默认地址");
    }

}