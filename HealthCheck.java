/***************************************************************
 * File Name     : HealthCheck.java
 * Description   : This controller provides a basic health check endpoint 
 *                 for the Classroom and Student Management Portal.
 * Package       : com.marvellous.MarvellousPoratl.controller
 * Date          : 26/06/2025
 * Author        : Shreya Siddharth Sasane
 ***************************************************************/

package com.marvellous.MarvellousPoratl.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * This REST controller is responsible for handling health check requests.
 * It ensures the application is up and running.
 */

@RestController
public class  HealthCheck
{
    /***************************************************************
     * Function Name : HealthCheck
     * Description   : Provides a simple string response indicating the 
     *                 service is up. This can be used as a basic health check
     *                 endpoint by deployment environments or monitoring tools.
     * Parameters    : None
     * Date          : 26/06/2025
     * Author        : Shreya Siddharth Sasane
     ***************************************************************/

    @GetMapping("HealthCheck")
    public String HealthCheck()
    {
        return "Every thing is Okay";
    }
}

