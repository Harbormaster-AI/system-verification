using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IApplicationStageHistoryRepository
{
    Task<ApplicationStageHistory?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<ApplicationStageHistory>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(ApplicationStageHistory applicationStageHistory, CancellationToken cancellationToken);
    Task UpdateAsync(ApplicationStageHistory applicationStageHistory, CancellationToken cancellationToken);
    Task DeleteAsync(ApplicationStageHistory applicationStageHistory, CancellationToken cancellationToken);


}
