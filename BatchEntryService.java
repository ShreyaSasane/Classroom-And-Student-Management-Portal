/***************************************************************
 * File Name     : BatchEntryService.java
 * Description   : This service class handles the business logic
 *                 related to batch entries. It interacts with 
 *                 the BatchEntryRepository to perform CRUD 
 *                 operations for the Classroom and Student 
 *                 Management Portal.
 * Package       : com.marvellous.MarvellousPoratl.service
 * Date          : 26/06/2025
 * Author        : Shreya Siddharth Sasane
 ***************************************************************/

package com.marvellous.MarvellousPoratl.service;

import com.marvellous.MarvellousPoratl.Entity.BatchEntry;
import com.marvellous.MarvellousPoratl.Repository.BatchEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BatchEntryService {

    @Autowired
    private BatchEntryRepository batchEntryRepository;

    // C : Create
    // HTTP verb : POST

    /***************************************************************
     * Function Name : saveEntry
     * Description   : Saves a new batch entry into the MongoDB database.
     * Parameters    : [BatchEntry batchEntry] - The batch entry to be saved
     * Date          : 26/06/2025
     * Author        : Shreya Siddharth Sasane
     ***************************************************************/
    public void saveEntry(BatchEntry batchEntry) {
        batchEntryRepository.save(batchEntry);
    }

    // R : Read all
    // HTTP verb : GET

    /***************************************************************
     * Function Name : getAll
     * Description   : Retrieves all batch entries from the database.
     * Parameters    : None
     * Date          : 26/06/2025
     * Author        : Shreya Siddharth Sasane
     ***************************************************************/
    public List<BatchEntry> getAll() {
        return batchEntryRepository.findAll();
    }

    // R : Read by ID
    // HTTP verb : GET

    /***************************************************************
     * Function Name : findById
     * Description   : Retrieves a specific batch entry by its ID.
     * Parameters    : [ObjectId id] - The unique ID of the batch
     * Date          : 26/06/2025
     * Author        : Shreya Siddharth Sasane
     ***************************************************************/
    public Optional<BatchEntry> findById(ObjectId id) {
        return batchEntryRepository.findById(id);
    }

    // D : Delete
    // HTTP verb : DELETE

    /***************************************************************
     * Function Name : deleteById
     * Description   : Deletes a batch entry by its ID.
     * Parameters    : [ObjectId id] - The unique ID of the batch
     * Date          : 26/06/2025
     * Author        : Shreya Siddharth Sasane
     ***************************************************************/
    public void deleteById(ObjectId id) {
        batchEntryRepository.deleteById(id);
    }
}
