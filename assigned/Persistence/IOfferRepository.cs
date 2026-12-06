using assigned.Domain;
using assigned.Contracts;

namespace assigned.Persistence;

public interface IOfferRepository
{
    Task<Offer?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Offer>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Offer offer, CancellationToken cancellationToken);
    Task UpdateAsync(Offer offer, CancellationToken cancellationToken);
    Task DeleteAsync(Offer offer, CancellationToken cancellationToken);

    Task AddToApprovalsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromApprovalsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);

}
