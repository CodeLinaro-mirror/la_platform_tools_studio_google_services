load("//tools/base/bazel:bazel.bzl", "iml_module")

iml_module(
    name = "google-services",
    srcs = ["src"],
    bundle_data = glob(["lib/licenses/**"]),
    iml_files = ["google-services.iml"],
    resources = ["resources"],
    tags = ["managed"],
    visibility = ["//visibility:public"],
    # do not sort: must match IML order
    runtime_deps = [
        "//tools/idea/platform/credential-store",
        "//tools/idea/platform/tasks-platform-impl",
        "//tools/idea/json",
        "//tools/idea/xml/relaxng",
        "//tools/idea/java/compiler/instrumentation-util-8",
        "//tools/idea/plugins/IntelliLang/intellilang-jps-plugin",
        "//tools/adt/idea/adt-branding",
    ],
    # do not sort: must match IML order
    deps = [
        "//tools/idea/.idea/libraries:Guava",
        "//tools/adt/idea/android[module]",
        "//tools/idea/platform/extensions[module]",
        "//tools/idea/platform/core-api[module]",
        "//tools/idea/platform/annotations[module]",
        "//tools/idea/.idea/libraries:JUnit4[test]",
        "//tools/studio/google/services:lib/google-api-services-analytics-v3-rev115-1.20.0",
        "//tools/idea/platform/platform-api[module]",
        "//tools/studio/google/cloud/tools/google-login-plugin:google-login-as[module]",
        "//tools/adt/idea/observable[module]",
    ],
)

java_import(
    name = "lib/google-api-services-analytics-v3-rev115-1.20.0",
    jars = ["lib/google-api-services-analytics-v3-rev115-1.20.0.jar"],
    tags = ["managed"],
    visibility = ["//visibility:public"],
)
