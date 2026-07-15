# couponreactclient

React single-page frontend for the coupon/product services in this repo, built with
[Create React App](https://github.com/facebook/create-react-app) and `axios` for HTTP calls to the
backend REST APIs (typically `resourceserverlatest` on port 8090, and/or `couponservice` /
`productservice` directly).

## Tech stack

- React 17
- axios
- react-scripts 3.4.4 (Create React App)

## Configuration

API base URLs are currently referenced directly from source (see `src/App.js`) rather than via an
environment file — check there before running against a different backend host/port.

## Running

```
npm install
npm start
```

Runs on [http://localhost:3000](http://localhost:3000) in development mode, with hot reload on edits.

## Other scripts

| Command | Description |
|---|---|
| `npm test` | Runs the test runner in interactive watch mode |
| `npm run build` | Builds a production bundle into `build/` |
| `npm run eject` | Ejects the CRA build config (one-way operation) |
