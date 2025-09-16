/***************************************************************
 * File Name     : BatchEntryRepository.java
 * Description   : This interface provides MongoDB access methods
 *                 for the BatchEntry entity. It uses Spring Data
 *                 MongoRepository to perform CRUD operations.
 * Package       : com.marvellous.MarvellousPoratl.Repository
 * Date          : 26/06/2025
 * Author        : Shreya Siddharth Sasane
 ***************************************************************/

package com.marvellous.MarvellousPoratl.Repository;

import com.marvellous.MarvellousPoratl.Entity.BatchEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

/**
 * Repository interface for BatchEntry.
 * Provides built-in CRUD operations using Spring Data MongoDB.
 */

@Component
public interface BatchEntryRepository extends MongoRepository<BatchEntry, ObjectId>
{

}
