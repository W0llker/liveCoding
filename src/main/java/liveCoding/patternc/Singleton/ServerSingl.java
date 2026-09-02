package liveCoding.patternc.Singleton;

public class ServerSingl {
    private static ServerSingl serverSingl;

    private ServerSingl() {
    }

    public synchronized static ServerSingl getInstance() {
        if(serverSingl == null) {
            serverSingl = new ServerSingl();
        }
        return serverSingl;
    }
}
