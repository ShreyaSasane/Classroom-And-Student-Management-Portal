/***************************************************************
 * File Name     : BatchEntry.java
 * Description   : This class represents a MongoDB document for
 *                 batch details in the Classroom and Student 
 *                 Management Portal.
 * Package       : com.marvellous.MarvellousPoratl.Entity
 * Date          : 26/06/2025
 * Author        : Shreya Siddharth Sasane
 ***************************************************************/

package com.marvellous.MarvellousPoratl.Entity;

import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

/**
 * This class is a MongoDB entity mapped to the "BatchDetails" collection.
 * It holds information related to a batch such as name and fees.
 */

@Document(collection = "BatchDetails")
@Data
public class BatchEntry
{
    private ObjectId id;
    private String name;
    private int fees;



}