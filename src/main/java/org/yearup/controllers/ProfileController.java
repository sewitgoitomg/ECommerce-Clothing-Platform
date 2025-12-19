package org.yearup.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.data.ProfileDao;
import org.yearup.data.UserDao;
import org.yearup.models.Profile;
import org.yearup.models.User;

import java.security.Principal;

@RestController
@RequestMapping("/profile")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class ProfileController
{
    private ProfileDao profileDao;
    private UserDao userDao;

    @Autowired
    public ProfileController(ProfileDao profileDao, UserDao userDao)
    {
        this.profileDao = profileDao;
        this.userDao = userDao;
    }

    @GetMapping
    public ResponseEntity<Profile> getProfile(Principal principal)
    {
        try
        {
            // Get the currently logged-in username
            String userName = principal.getName();

            // Find database user by username
            User user = userDao.getByUserName(userName);
            int userId = user.getId();

            // Get the profile for this user
            Profile profile = profileDao.getByUserId(userId);

            if (profile == null)
            {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

            return new ResponseEntity<>(profile, HttpStatus.OK);
        }
        catch(Exception ex)
        {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Oops... our bad.");
        }
    }

    @PutMapping
    public ResponseEntity<Void> updateProfile(Principal principal, @RequestBody Profile profile)
    {
        try
        {
            // get the currently logged-in username
            String userName = principal.getName();

            // find database user by username
            User user = userDao.getByUserName(userName);
            int userId = user.getId();

            // update the profile for this user
            profileDao.update(userId, profile);

            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        catch(Exception ex)
        {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Oops... our bad.");
        }
    }
}











































































