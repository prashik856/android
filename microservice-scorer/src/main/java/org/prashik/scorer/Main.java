package org.prashik.scorer;

import io.helidon.config.Config;
import io.helidon.logging.common.LogConfig;
import io.helidon.webserver.WebServer;
import io.helidon.webserver.http.HttpRouting;

import static io.helidon.config.ConfigSources.classpath;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LogConfig.configureRuntime();

        Config config = Config.global();

        WebServer.builder()
            .config(config.get("server"))
            .routing(Main::routing)
            .build()
            .start();
    }

    private static void routing(HttpRouting.Builder routing) {
        routing.get("/", (req, res) -> res.send("Hello World Prashik!"));
    }
}