package com.sky.controller.admin;

import com.sky.constant.JwtClaimsConstant;
import com.sky.context.BaseContext;
import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import com.sky.properties.JwtProperties;
import com.sky.result.PageResult;
import com.sky.result.ResponseEntityWrapper;
import com.sky.service.EmployeeService;
import com.sky.utils.JwtUtil;
import com.sky.vo.EmployeeLoginVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 员工管理
 */
@RestController
@RequestMapping("/admin/employee")
@Slf4j
@Api(tags = "员工相关接口")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private JwtProperties jwtProperties;

    /**
     * 登录
     *
     * @param employeeLoginDTO
     * @return
     */
    @PostMapping("/login")
    @ApiOperation(value = "员工登录")
    public ResponseEntity<ResponseEntityWrapper<EmployeeLoginVO>> login(@RequestBody EmployeeLoginDTO employeeLoginDTO) {
        log.info("员工登录：{}", employeeLoginDTO);

        Employee employee = employeeService.login(employeeLoginDTO);

        //登录成功后，生成jwt令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.EMP_ID, employee.getId());
        System.out.println(BaseContext.getCurrentId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);

        EmployeeLoginVO employeeLoginVO = EmployeeLoginVO.builder()
                .id(employee.getId())
                .userName(employee.getUsername())
                .name(employee.getName())
                .token(token)
                .build();

        return ResponseEntityWrapper.success(employeeLoginVO);
    }

    /**
     * 退出
     *
     * @return
     */
    @PostMapping("/logout")
    @ApiOperation(value = "员工退出")
    public ResponseEntity<ResponseEntityWrapper<String>> logout() {
        return ResponseEntityWrapper.success();
    }

    /**
     * 新增员工
     *
     * @param employeeDTO
     * @return
     */
    @PostMapping
    @ApiOperation(value = "新增员工")
    public ResponseEntity<ResponseEntityWrapper<Object>> save(@RequestBody EmployeeDTO employeeDTO) {
        log.info("新增员工：{}", employeeDTO);
        employeeService.save(employeeDTO);
        return ResponseEntityWrapper.success();
    }
    /**
     * 分页查询
     *
     * @param employeePageQueryDTO
     */
    @GetMapping("/page")
    @ApiOperation(value = "分页查询员工")
    public ResponseEntity<ResponseEntityWrapper<PageResult>> page(EmployeePageQueryDTO employeePageQueryDTO) {
        log.info("分页查询员工：{}", employeePageQueryDTO);
        PageResult pageResult = employeeService.pageQuery(employeePageQueryDTO);
        return ResponseEntityWrapper.success(pageResult);
    }
    /**
     * 启用或禁用员工
     *
     * @param status 状态 0：禁用 1：启用
     * @param id     员工id
     **/
    @PostMapping("/status/{status}")
    @ApiOperation(value = "启用或禁用员工账号")
    public ResponseEntity<ResponseEntityWrapper<Object>> startOrStop(@PathVariable Integer status, Long id) {
        log.info("启用或禁用员工账号：status={},id={}", status, id);
        employeeService.startOrStop(status, id);
        return ResponseEntityWrapper.success();
    }
    /**
     * 根据id查询员工信息
     *
     * @param id 员工id
     * @return
     */
    @GetMapping("/{id}")
    @ApiOperation(value = "根据id查询员工")
    public ResponseEntity<ResponseEntityWrapper<Employee>> getEmployeeById(@PathVariable Long id){
        log.info("根据id查询员工：id={}", id);
        Employee employee = employeeService.getEmployeeById(id);
        return ResponseEntityWrapper.success(employee);
    }
    /**
     * 编辑员工信息
     *
     * @param employeeDTO
     * @return
     */
    @PutMapping
    @ApiOperation(value = "编辑员工信息")
    public ResponseEntity<ResponseEntityWrapper<Object>> update(@RequestBody EmployeeDTO employeeDTO) {
        log.info("编辑员工信息：{}", employeeDTO);
        employeeService.update(employeeDTO);
        return ResponseEntityWrapper.success();
    }
}