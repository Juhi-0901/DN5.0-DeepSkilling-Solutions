import axios from 'axios';

jest.mock('axios');

describe('api', () => {
  it('mocks axios and returns a fake user list', async () => {
    const users = [{ id: 1, name: 'Alice' }];
    const mockGet = jest.fn().mockResolvedValue({ data: users });
    axios.create.mockReturnValue({ get: mockGet });

    // require after mocking so the client is created against our mock
    const { fetchUsers } = require('../services/api');
    const result = await fetchUsers();

    expect(mockGet).toHaveBeenCalledWith('/users');
    expect(result).toEqual(users);
  });

  it('demonstrates jest.fn spies', () => {
    const cb = jest.fn(x => x * 2);
    [1, 2, 3].forEach(cb);
    expect(cb).toHaveBeenCalledTimes(3);
    expect(cb).toHaveBeenCalledWith(2);
    expect(cb.mock.results.map(r => r.value)).toEqual([2, 4, 6]);
  });
});
