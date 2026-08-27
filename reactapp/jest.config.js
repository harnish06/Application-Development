module.exports = {
  testEnvironment: 'jsdom',

  transform: {
    '^.+\\.[jt]sx?$': 'babel-jest',
  },

  // Ignore all of node_modules except axios/follow-redirects
  transformIgnorePatterns: [
    '/node_modules/(?!(axios/lib|follow-redirects/lib)/)'
  ],

  moduleNameMapper: {
    '^axios$': require.resolve('axios/lib/axios.js'),
    '^canvas$': '<rootDir>/src/tests/__mocks__/canvas.js',
  },

  setupFiles: [
    '<rootDir>/src/tests/setupTests.js',
  ],
};