package in.ashokit.api;

import in.ashokit.entity.FriendEntity;
import in.ashokit.service.FriendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class FriendRestController {

    @Autowired
    FriendService service;

    @PostMapping(value = "/friend-contact/add", produces = "application/json", consumes = "application/json")
    public ResponseEntity<FriendEntity> addFriend(@RequestBody FriendEntity  friend) {
        FriendEntity newEntity = service.addFriendContact(friend);
        if ( newEntity != null )
            return  new ResponseEntity<>(newEntity, HttpStatus.OK);
        else
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
    }

    @GetMapping( value = "/friend-contacts/{phoneNumber}")
    public List<Object[]> getFriendsContacts(@PathVariable Long phoneNumber) {
        return service.readFriendsContacts(phoneNumber);
    }

}
