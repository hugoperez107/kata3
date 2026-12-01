package software.ulpgc.kata3;

import com.google.gson.*;
import software.ulpgc.kata3.adapters.ConsoleUserDisplay;
import software.ulpgc.kata3.adapters.RandomUserStore;
import software.ulpgc.kata3.adapters.UserResponseDto;
import software.ulpgc.kata3.domain.model.User;
import software.ulpgc.kata3.ports.UserDisplay;
import software.ulpgc.kata3.ports.UserStore;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class Main {
    public static void main(String[] args) throws URISyntaxException, IOException, InterruptedException {
        UserStore userStore = new RandomUserStore(20);
        List<User> users = userStore.load();
        UserResponseDto response = new UserResponseDto(users);
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        System.out.println(gson.toJson(response));
    }
}
