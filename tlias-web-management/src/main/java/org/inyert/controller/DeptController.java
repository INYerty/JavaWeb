package org.inyert.controller;

import jakarta.servlet.ServletRequest;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.inyert.anno.Log;
import org.inyert.mapper.DeptMapper;
import org.inyert.pojo.Dept;
import org.inyert.pojo.Result;
import org.inyert.service.DeptService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j

@RestController

@RequestMapping("/depts")  /* 路径在类前面定义了为/depts 所以下面的方法可以省略路径，本质是类上面的路径拼接上方法的路径*/
public class DeptController {
    //固定代码噢~~  ↓ ，如果使用了Lombok，在类前面直接加@Slf4j
    /*private static final Logger logger = LoggerFactory.getLogger(DeptController.class);  */

    @Autowired
    private DeptService deptService;
    @Autowired
    private ServletRequest httpServletRequest;
    @Autowired
    private DeptMapper deptMapper;

    /*@RequestMapping(value = "/depts",method = RequestMethod.GET)*/
    @GetMapping   /*路径在类前面定义了为/depts 所以可以省略路径，本质是类上面的路径拼接上方法的路径*/
    /*@GetMapping("/depts") //限定请求方式为 GET*/
    public Result list(HttpServletRequest httpServletRequest) {
        /*System.out.println("查询全部的部门数据");*/
        log.info("查询所有部门");
        List<Dept> depts = deptService.FindAll();
        return Result.success(depts);      //额外给前端返回select的结果depts

    }

    //接受请求数据(简单参数)
    /*@RequestMapping(value = "/depts", method = RequestMethod.DELETE)*/
    @DeleteMapping   /*路径在类前面定义了为/depts 所以可以省略路径，本质是类上面的路径拼接上方法的路径*/
    /*@DeleteMapping("/depts")*/
    /*方法一：*/
    /*public Result delete(HttpServletRequest request){ //request用来接收id的字段名所在的column的值
        String idStr = request.getParameter("id");// getparameter()返回的类型永远是字符串类型
        int id = Integer.parseInt(idStr);// 将字符串转换成int类型
        System.out.println("根据ID删除部门"+ id);
        return Result.success();
    }*/


    /*方法二：*/
    /*注意requestParam注解的required属性，默认为true，表示这个参数是必须传递，不能为null;
    可以改为false，表示这个参数可以不传递（结果返回NULL）*/
    /*public Result delete(@RequestParam(value = "id", required = false) Integer deptId)
    {
        System.out.println("根据ID删除部门:"+ deptId);
        return Result.success();
    }*/

    /*方法三：如果前端传递的请求参数名与服务端方法的形参变量名相同时，直接定义方法形参即可接收。
    (省略@RequestParam)*/
    @Log
    public Result delete(Integer id){
        deptService.deleteDeptByid(id);
        /*System.out.println("根据ID删除部门:"+ id);*/
        log.info("根据ID删除部门:{}",id);
        return Result.success();
    }
    @PostMapping  /*路径在类前面定义了为/depts 所以可以省略路径，本质是类上面的路径拼接上方法的路径*/
    /*@PostMapping("/depts")*/
    @Log
    public Result add(@RequestBody Dept dept){ //@RequestBody注解，将前端传递的JSON数据转为Dept对象
        deptService.addDept(dept);
        /*System.out.println("添加部门:"+ dept);*/
        log.info("添加部门:{}",dept);
        return Result.success();
    }


    /*根据id查询部门*/

    @GetMapping("/{id}")  /* "/depts"路径在类前面定义了为/depts 所以可以省略路径，本质是类上面的路径拼接上方法的路径*/
    /*@GetMapping("/depts/{id}")*/
    //@PathVariable("路径参数名")获取路径参数的值
    //简化：如果路径参数@PathVariable("id")里面的id和形参变量名(Integer deptId)一致(现在不一样)，可以简写为@PathVariable
    public Result getDeptById(@PathVariable("id") Integer deptId){
        Dept dept = deptService.getDeptById(deptId); //可以封装成Dept 不用List<Dept> 因为查询结果只会返回一个部门数据
        /*System.out.println("根据ID查询部门:"+ deptId);*/
        log.info("根据ID查询部门:{}",deptId);
        return Result.success(dept);
    }


    /*修改部门*/
    @PutMapping   /* "/depts"路径在类前面定义了为/depts 所以可以省略路径，本质是类上面的路径拼接上方法的路径*/
    /*@PutMapping("/depts")*/
    @Log
    public Result updateDepts(@RequestBody Dept dept){
        deptService.updateDept(dept);
        /*System.out.println("修改部门:"+ dept);*/
        log.info("修改部门:{}",dept);
        return Result.success();
    }





}
