using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface ISourcingChannelRepository
{
    Task<SourcingChannel?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<SourcingChannel>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(SourcingChannel sourcingChannel, CancellationToken cancellationToken);
    Task UpdateAsync(SourcingChannel sourcingChannel, CancellationToken cancellationToken);
    Task DeleteAsync(SourcingChannel sourcingChannel, CancellationToken cancellationToken);

    Task AddToJobPostingsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromJobPostingsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);

}
