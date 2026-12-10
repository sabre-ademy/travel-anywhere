# Getting Started

## BE
### Setup
- Open the `travel-anywhere-be` as a separate inteliji project

- Install dependencies using build maven:
  - `maven -> travel-anywhere-be -> lifecycle -> clean, install`

- Add generated sources directory as a source root:
- Click right on `target/generated-sources` -> `Mark Directory as` -> `Generated Sources Root`

- Run the application:
  - Navigate to `TravelAnywhereBeApplication` class and run it.
## UI
### prerequisites

 - BE application running localy

### Setup

- Navigate to the `travel-anywhere-ui` directory
  - ```cd travel-anywhere-ui```

- Install dependencies:
  - ```npm install```

- Run the development server:
  - ```npm run dev ```

## QA
### prerequisites

- BE application running locally
- UI application running locally

### Setup
- Open the `travel-anywhere-ui-qa` as a separate IntelliJ project

- Install dependencies using Maven:
  - `cd travel-anywhere-ui-qa && mvn test -DatkToken=<your_authorization_token>`

- To run the BE API tests, start the backend and run:
  - `cd travel-anywhere-be-qa && mvn test`

- To run UI unit and integration tests:
  - `cd travel-anywhere-ui && npm install && npm test`

- To run the UI production build:
  - `cd travel-anywhere-ui && npm run build`

- The Playwright UI suite requires Chromium. Its booking-flow test also requires a valid ATK token and access to the Sabre API.
- Test strategy, test cases, and environment requirements are documented in `TEST_STRATEGY.md`. Known defects are listed in `errors.txt`.