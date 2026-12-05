using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface ICandidateRepository
{
    Task<Candidate?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Candidate>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Candidate candidate, CancellationToken cancellationToken);
    Task UpdateAsync(Candidate candidate, CancellationToken cancellationToken);
    Task DeleteAsync(Candidate candidate, CancellationToken cancellationToken);

    Task AddToApplicationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromApplicationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToResumesAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromResumesAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToReferralsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromReferralsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToCommunicationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromCommunicationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);

}
