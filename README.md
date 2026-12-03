# idporten-metric-constants-lib
Constants used for metrics

Failed calls from an application to another system are counted in `app_exceptions` (`MetricNames.APP_EXCEPTION_NAME`),
tagged with:

| Tag              | Values (`MetricValues`)                                     |
|------------------|-------------------------------------------------------------|
| `system`         | `internal_api`, `external_api`, `redis`, `database`         |
| `exception_type` | `connect`, `timeout`, `server_error` (the api answered 5xx) |

Tag names are in `MetricCategories`, and counter descriptions in `MetricDescriptions`.
