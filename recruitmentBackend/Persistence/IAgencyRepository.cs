using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IAgencyRepository
{
    Task<Agency?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Agency>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Agency agency, CancellationToken cancellationToken);
    Task UpdateAsync(Agency agency, CancellationToken cancellationToken);
    Task DeleteAsync(Agency agency, CancellationToken cancellationToken);

    Task AddToRecruitersAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromRecruitersAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToVendorAgreementsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromVendorAgreementsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToBackgroundChecksAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromBackgroundChecksAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);

}
