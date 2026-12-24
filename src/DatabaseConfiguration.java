public class DatabaseConfiguration {
    private final String databaseUrl;
    private final String username;
    private final String password;
    private final int maxConnections;
    private final boolean enableCache;
    private final boolean readOnly;

    private DatabaseConfiguration(Builder builder){
        this.databaseUrl=builder.databaseUrl;
        this.username=builder.username;
        this.password=builder.password;
        this.maxConnections=builder.maxConnections;
        this.enableCache=builder.enableCache;
        this.readOnly=builder.readOnly;
    }
    public String getDatabaseUrl() {
        return databaseUrl;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
    public int getMaxConnections() {
        return maxConnections;
    }

    public boolean isEnableCache() {
        return enableCache;
    }

    public boolean isReadOnly() {
        return readOnly;
    }

    @Override
    public String toString() {
        return "DatabaseConfiguration{" +
                "databaseUrl='" + databaseUrl + '\'' +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", maxConnections=" + maxConnections +
                ", enableCache=" + enableCache +
                ", readOnly=" + readOnly +
                '}';
    }

    public static class Builder{
        private  String  databaseUrl;
        private  String username;
        private  String  password;
        private  int maxConnections=10;
        private  boolean enableCache=true;
        private boolean readOnly=true;

        public Builder(
                String databaseUrl,
                String username,
                String password
        ) {
            this.databaseUrl = databaseUrl;
            this.username = username;
            this.password = password;
        }


        public Builder maxConnections(int maxConnections) {

            if (maxConnections <= 0) {
                throw new IllegalArgumentException(
                        "Max connections must be positive"
                );
            }

            this.maxConnections = maxConnections;
            return this;
        }
        public Builder readOnly(boolean readOnly){
            this.readOnly=readOnly;
            return this;
        }

        public Builder enableCache(boolean enableCache){
            this.enableCache=enableCache;
            return  this;
        }
        public DatabaseConfiguration build(){
            
            return new DatabaseConfiguration(this);
        }

        @Override
        public String toString() {
            return "Builder{" +
                    "databaseUrl='" + databaseUrl + '\'' +
                    ", username='" + username + '\'' +
                    ", password='" + password + '\'' +
                    ", maxConnections=" + maxConnections +
                    ", enableCache=" + enableCache +
                    ", readOnly=" + readOnly +
                    '}';
        }
    }
}
