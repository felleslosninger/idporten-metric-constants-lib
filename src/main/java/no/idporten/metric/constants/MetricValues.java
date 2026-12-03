package no.idporten.metric.constants;

public class MetricValues {

    // for internal apis inside namespace
    public final static String EXTERNAL_SYSTEM_INTERNAL_API= "internal_api";

    // for external apis outside of namespace
    public final static String EXTERNAL_SYSTEM_EXTERNAL_API= "external_api";
    public final static String EXTERNAL_SYSTEM_REDIS= "redis";
    public final static String EXTERNAL_SYSTEM_DB= "database";

    // exception_type values for app_exceptions
    public final static String EXCEPTION_TYPE_CONNECT= "connect";
    public final static String EXCEPTION_TYPE_TIMEOUT= "timeout";
    // the api was reached but answered with a 5xx server error
    public final static String EXCEPTION_TYPE_SERVER_ERROR= "server_error";

    // oidc operations
    public final static String OIDC_OPERATION_AUTH_DURATION = "auth_duration";

    // status of a request to an external api: the http status code, or IO_ERROR when no response was received
    public final static String STATUS_IO_ERROR = "io_error";

}
