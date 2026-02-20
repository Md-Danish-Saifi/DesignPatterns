package SingletonDesignPattern;

public class SongletonWithHolder {

        private SongletonWithHolder(){}

        private static final class SingletonHolder {
            static final SongletonWithHolder singleton = new SongletonWithHolder();
        }

        public static synchronized SongletonWithHolder getInstance(){
            return SingletonHolder.singleton;
        }


}
