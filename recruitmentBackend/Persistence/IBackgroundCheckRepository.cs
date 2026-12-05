using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IBackgroundCheckRepository
{
    Task<BackgroundCheck?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<BackgroundCheck>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(BackgroundCheck backgroundCheck, CancellationToken cancellationToken);
    Task UpdateAsync(BackgroundCheck backgroundCheck, CancellationToken cancellationToken);
    Task DeleteAsync(BackgroundCheck backgroundCheck, CancellationToken cancellationToken);


}
