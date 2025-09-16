package com.marvellous.MarvellousPoratl.controller;

import com.marvellous.MarvellousPoratl.Entity.BatchEntry;
import com.marvellous.MarvellousPoratl.service.BatchEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Optional;

/**
 * ============================================================================
 * Class Name     : BatchEntryController
 * Description    : This is the controller class for managing batch entries.
 *                  It provides REST endpoints for performing Create, Read,
 *                  Update, and Delete (CRUD) operations on batch data.
 *
 * Date           : 26/06/2025
 * Author         : Shreya Siddharth Sasane
 * ============================================================================
 */

@RestController@RequestMapping("/batches")
public class BatchEntryController
{

    @Autowired
    private BatchEntryService batchEntryService;

    /**
     * ============================================================================
     * Function Name   : getAll
     * Description     : This function retrieves all batch records from the database.
     *                   It returns a list of all existing batch entries, or a 404 
     *                   status if no data is found.
     *
     * Parameters      : None
     *
     * Date            : 26/06/2025
     * Author          : Shreya Siddharth Sasane
     * ============================================================================
     */

    @GetMapping
    public ResponseEntity<?> getAll()
    {
        List<BatchEntry> allData = batchEntryService.getAll();

        if((allData != null) && !allData.isEmpty())
        {
            return new ResponseEntity<>(allData, HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    /**
     * ============================================================================
     * Function Name   : createEntry
     * Description     : This function creates a new batch entry by accepting the
     *                   data from the request body and saving it to the database.
     *                   It returns the saved entry with a 201 status if successful,
     *                   or a 400 status if an error occurs.
     *
     * Parameters      : BatchEntry myentry - Contains batch data from client request
     *
     * Date            : 26/06/2025
     * Author          : Shreya Siddharth Sasane
     * ============================================================================
     */

    public ResponseEntity<BatchEntry> createEntry(@RequestBody BatchEntry myentry)
    {
        try
        {
            batchEntryService.saveEntry(myentry);
            return new ResponseEntity<BatchEntry>(myentry, HttpStatus.CREATED);
        }
        catch (Exception eobj)
        {
            return new ResponseEntity<BatchEntry>(HttpStatus.BAD_REQUEST);
        }
    }
    @GetMapping("/Id/{myid}")
    /**
     * ============================================================================
     * Function Name   : getBatchEntryById
     * Description     : This function retrieves a specific batch entry using the
     *                   provided ObjectId. It returns the entry with a 200 status
     *                   if found, or a 400 status if not found.
     *
     * Parameters      : ObjectId myid - The ID of the batch entry to retrieve
     *
     * Date            : 26/06/2025
     * Author          : Shreya Siddharth Sasane
     * ============================================================================
     */

    public ResponseEntity<BatchEntry> getBatchEntryById(@PathVariable ObjectId myid)
    {
       // return batchEntryService.findById(myid).orElse( null);
        Optional<BatchEntry> batchEntry = batchEntryService.findById(myid);
        if(batchEntry.isPresent())
        {
            return new ResponseEntity<BatchEntry>(batchEntry.get(), HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<BatchEntry>(HttpStatus.BAD_REQUEST);
        }

    }

    @DeleteMapping("/Id/{myid}")
    /**
     * ============================================================================
     * Function Name   : deleteById
     * Description     : This function deletes an existing batch entry based on the
     *                   provided ObjectId. It returns a 204 (No Content) response
     *                   to indicate successful deletion.
     *
     * Parameters      : ObjectId myid - The ID of the batch entry to delete
     *
     * Date            : 26/06/2025
     * Author          : Shreya Siddharth Sasane
     * ============================================================================
     */

    public ResponseEntity<?> deleteById(@PathVariable ObjectId myid)
    {
        batchEntryService.deleteById(myid);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/Id/{myid}")

    /**
     * ============================================================================
     * Function Name   : updateEntryByid
     * Description     : This function updates an existing batch entry using its ID.
     *                   It takes updated data from the request body, modifies the 
     *                   existing record, and saves it back to the database.
     *                   Returns 200 OK on success or 204 No Content if ID is invalid.
     *
     * Parameters      : ObjectId myid     - The ID of the batch entry to update
     *                   BatchEntry myentry - The updated batch data
     *
     * Date            : 26/06/2025
     * Author          : Shreya Siddharth Sasane
     * ============================================================================
     */
    
    public ResponseEntity<?> updateEntryByid(@PathVariable ObjectId myid, @RequestBody BatchEntry myentry)
    {
        BatchEntry old = batchEntryService.findById(myid).orElse(null);
        if(old != null)
        {
            old.setName(myentry.getName());
            old.setFees(myentry.getFees());

            batchEntryService.saveEntry(old);
            return new ResponseEntity<>(old,HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

    }
}
