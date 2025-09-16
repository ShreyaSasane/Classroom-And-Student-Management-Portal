/***************************************************************
 * File Name     : MarvellousPoratlApplication.java
 * Description   : This is the main class for starting the Spring Boot 
 *                 application for the Classroom and Student Management Portal.
 * Package       : com.marvellous.MarvellousPoratl
 * Date          : 26/06/2025
 * Author        : Shreya Siddharth Sasane
 ***************************************************************/

package com.marvellous.MarvellousPoratl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MarvellousPoratlApplication {

    /***************************************************************
     * Function Name : main
     * Description   : The entry point for the Spring Boot application. 
     *                 It initializes the Spring context and starts the app.
     * Parameters    : [String[] args] - Command-line arguments
     * Date          : 26/06/2025
     * Author        : Shreya Siddharth Sasane
     ***************************************************************/
    public static void main(String[] args) {
        SpringApplication.run(MarvellousPoratlApplication.class, args);
    }
}


