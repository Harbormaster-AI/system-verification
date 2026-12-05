using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IOfferApprovalRepository
{
    Task<OfferApproval?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<OfferApproval>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(OfferApproval offerApproval, CancellationToken cancellationToken);
    Task UpdateAsync(OfferApproval offerApproval, CancellationToken cancellationToken);
    Task DeleteAsync(OfferApproval offerApproval, CancellationToken cancellationToken);


}
