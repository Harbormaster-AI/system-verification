using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IHiringManagerRepository
{
    Task<HiringManager?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<HiringManager>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(HiringManager hiringManager, CancellationToken cancellationToken);
    Task UpdateAsync(HiringManager hiringManager, CancellationToken cancellationToken);
    Task DeleteAsync(HiringManager hiringManager, CancellationToken cancellationToken);

    Task AddToJobRequisitionsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromJobRequisitionsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);

}
