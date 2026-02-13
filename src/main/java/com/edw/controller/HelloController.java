package com.edw.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <pre>
 *  com.edw.controller.HelloController
 * </pre>
 *
 * @author Muhammad Edwin < edwin at redhat dot com >
 * 10 Feb 2026 10:41
 */
@RestController
public class HelloController {
    @RequestMapping("/")
    public String index() {
        return "hello world";
    }
}
