using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IOrganizationRepository
{
    Task<Organization?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Organization>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Organization organization, CancellationToken cancellationToken);
    Task UpdateAsync(Organization organization, CancellationToken cancellationToken);
    Task DeleteAsync(Organization organization, CancellationToken cancellationToken);

    Task AddToDepartmentsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromDepartmentsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToRecruitersAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromRecruitersAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToHiringManagersAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromHiringManagersAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToSourcingChannelsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromSourcingChannelsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToVendorAgreementsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromVendorAgreementsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToJobRequisitionsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromJobRequisitionsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);

}
