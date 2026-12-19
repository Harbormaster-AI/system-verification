using assigned.Domain;
using assigned.Contracts;

namespace assigned.Persistence;

public interface IDisputeRepository
{
    Task<Dispute?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Dispute>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Dispute dispute, CancellationToken cancellationToken);
    Task UpdateAsync(Dispute dispute, CancellationToken cancellationToken);
    Task DeleteAsync(Dispute dispute, CancellationToken cancellationToken);


}
