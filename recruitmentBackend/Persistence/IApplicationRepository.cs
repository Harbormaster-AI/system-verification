using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IApplicationRepository
{
    Task<Application?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Application>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Application application, CancellationToken cancellationToken);
    Task UpdateAsync(Application application, CancellationToken cancellationToken);
    Task DeleteAsync(Application application, CancellationToken cancellationToken);

    Task AddToInterviewsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromInterviewsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToAssessmentsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromAssessmentsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToBackgroundChecksAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromBackgroundChecksAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToStageHistoryAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromStageHistoryAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToCommunicationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromCommunicationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);

}
