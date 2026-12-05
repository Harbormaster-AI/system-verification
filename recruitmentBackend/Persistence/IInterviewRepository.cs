using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IInterviewRepository
{
    Task<Interview?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Interview>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Interview interview, CancellationToken cancellationToken);
    Task UpdateAsync(Interview interview, CancellationToken cancellationToken);
    Task DeleteAsync(Interview interview, CancellationToken cancellationToken);

    Task AddToInterviewersAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromInterviewersAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToFeedbackAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromFeedbackAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);

}
